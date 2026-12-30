package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A344534 For any number n with binary expansion Sum_{k = 1..m} 2^e_k (where 0 &lt;= e_1 &lt; ... &lt; e_m), a(n) = Product_{k = 1..m} prime(1+A002262(e_k))^2^A025581(e_k) (where prime(k) denotes the k-th prime number).
 * @author Gregory Morse
 */
public class A344534 extends Sequence0 implements DirectSequence {

  private final boolean mTranspose;
  private long mN = -1;

  protected A344534(final boolean transpose) {
    mTranspose = transpose;
  }

  /** Construct the sequence. */
  public A344534() {
    this(false);
  }

  @Override
  public Z a(final Z n) {
    Z product = Z.ONE;
    for (int e = 0; e < n.bitLength(); ++e) {
      if (n.testBit(e)) {
        final int row = Functions.TRINV.i(e);
        final int col = (int) (e - (long) row * (row + 1) / 2);
        final int x = mTranspose ? row - col : col;
        product = product.multiply(Functions.PRIME.z(x + 1).pow(Z.ONE.shiftLeft(row - x)));
      }
    }
    return product;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
