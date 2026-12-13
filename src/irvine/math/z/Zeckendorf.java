package irvine.math.z;

import java.util.stream.IntStream;

import irvine.math.function.Functions;

/**
 * Binary masks for the ordinary and dual Fibonacci representations.
 * @author Gregory Morse
 */
public final class Zeckendorf {

  private Zeckendorf() { }

  /**
   * Encode a nonnegative integer as a sum of nonconsecutive Fibonacci numbers.
   * @param n integer to encode
   * @return the mask, with bit j representing Fibonacci(j+2)
   */
  public static Z encode(final Z n) {
    Z low = Z.ZERO;
    Z high = Z.ONE;
    int k = -1;
    while (high.compareTo(n) <= 0) {
      final Z next = high.add(low);
      low = high;
      high = next;
      ++k;
    }
    Z remaining = n;
    Z bits = Z.ZERO;
    while (!remaining.isZero()) {
      if (low.compareTo(remaining) <= 0) {
        bits = bits.setBit(k - 1);
        remaining = remaining.subtract(low);
      }
      final Z previous = high.subtract(low);
      high = low;
      low = previous;
      --k;
    }
    return bits;
  }

  /**
   * Enumerate the indices of selected Fibonacci numbers.
   * @param bits mask from a Fibonacci representation
   * @return indices, smallest first
   */
  public static IntStream indices(final Z bits) {
    return IntStream.range(0, bits.bitLength()).filter(bits::testBit).map(k -> k + 2);
  }

  /**
   * Interpret a binary mask as a sum of Fibonacci numbers.
   * @param bits mask, with bit j representing Fibonacci(j+2)
   * @return represented integer
   */
  public static Z decode(final Z bits) {
    return indices(bits).mapToObj(Functions.FIBONACCI::z).reduce(Z.ZERO, Z::add);
  }

  /**
   * Encode the dual representation (no consecutive zero bits below the leading one).
   * @param n integer to encode
   * @return the dual mask
   */
  public static Z dual(final Z n) {
    Z low = Z.ONE;
    Z high = Z.TWO;
    int length = 0;
    final Z target = n.add(2);
    // Choose the least length L with F(L+3)-2 >= n. The deficit
    // is below F(L+1), so its greedy encoding fits below the top bit.
    while (high.compareTo(target) < 0) {
      final Z next = high.add(low);
      low = high;
      high = next;
      ++length;
    }
    return Z.ONE.shiftLeft(length).subtract(1).xor(encode(high.subtract(target)));
  }

  /**
   * Product of all run lengths in the ordinary representation.
   * @param bits binary mask of the representation
   * @return product of run lengths
   */
  public static Z runProduct(final Z bits) {
    Z product = Z.valueOf(Math.max(1, bits.getLowestSetBit()));
    int previous = -1;
    for (int k = 0; k < bits.bitLength(); ++k) {
      if (bits.testBit(k)) {
        if (previous >= 0) {
          product = product.multiply(k - previous - 1);
        }
        previous = k;
      }
    }
    return product;
  }
}
