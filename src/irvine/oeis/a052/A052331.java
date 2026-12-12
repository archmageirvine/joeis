package irvine.oeis.a052;

import irvine.factor.factor.FermiDirac;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A052331 Inverse of A052330; A binary encoding of Fermi-Dirac factorization of n, shown in decimal.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A052331 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return FermiDirac.encode(Z.valueOf(++mN));
  }
}
