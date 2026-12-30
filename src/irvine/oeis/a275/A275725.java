package irvine.oeis.a275;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A275725 a(n) = A275723(A002110(1+A084558(n)), n); prime factorization encodings of cycle-polynomials computed for finite permutations listed in the order that is used in tables A060117 / A060118.
 * @author Gregory Morse
 */
public class A275725 extends LambdaSequence {

  /** Construct the sequence. */
  public A275725() {
    super(0, n -> {
      final int[] digits = new int[Long.SIZE];
      int size = 0;
      long k = n;
      while (k != 0) {
        ++size;
        digits[size] = (int) (k % (size + 1));
        k /= size + 1;
      }
      Z product = Z.ONE;
      for (int j = 0; j <= size; ++j) {
        int i = j;
        while (digits[i] != 0) {
          i -= digits[i];
        }
        product = product.multiply(Functions.PRIME.z(i + 1));
      }
      return product;
    });
  }
}
