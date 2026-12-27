package irvine.oeis.a308;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a001.A001008;
import irvine.oeis.triangle.DivisorRows;

/**
 * A308969 Table, read by rows: row n contains the prime divisors of A001008 (numerator of n-th harmonic number), without repetitions.
 * @author Gregory Morse
 */
public class A308969 extends DivisorRows {

  /** Construct the sequence. */
  public A308969() {
    super(1, new A001008(), n -> n.isOne() ? new Z[] {Z.ONE} : Jaguar.factor(n).toZArray());
  }
}
