package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A297208 a(0)=0; for n &gt;= 1, a(n) = a(n-1-A023416(n)) + A000120(n).
 * @author Gregory Morse
 */
public class A297208 extends CachedSequence {

  /** Construct the sequence. */
  public A297208() {
    super(0, (self, n) -> n.isZero() ? Z.ZERO : self.a(n.subtract(1L + n.bitLength() - n.bitCount())).add(n.bitCount()));
  }
}
