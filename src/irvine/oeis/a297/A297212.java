package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A297212 a(0)=1; a(1)=1; for n &gt;= 2, a(n) = a(A023416(n)) + a(A000120(n)).
 * @author Gregory Morse
 */
public class A297212 extends CachedSequence {

  /** Construct the sequence. */
  public A297212() {
    super(0, (self, n) -> n.bitLength() < 2 ? Z.ONE : self.a(n.bitLength() - n.bitCount()).add(self.a(n.bitCount())));
  }
}
