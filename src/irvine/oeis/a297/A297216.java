package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A297216 a(0)=1; a(1)=1; for n &gt;= 2, a(n) = a(n-A000120(n)) + a(n-1-A023416(n)).
 * @author Gregory Morse
 */
public class A297216 extends CachedSequence {

  /** Construct the sequence. */
  public A297216() {
    super(0, (self, n) -> n.bitLength() < 2 ? Z.ONE : self.a(n.subtract(n.bitCount())).add(self.a(n.subtract(1L + n.bitLength() - n.bitCount()))));
  }
}
