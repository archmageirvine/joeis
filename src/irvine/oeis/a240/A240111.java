package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a049.A049417;

/**
 * A240111 Numbers for which the value of the Dedekind psi function (A001615) are less than the value of the infinitary Dedekind psi function (A049417).
 * @author Gregory Morse
 */
public class A240111 extends FilterSequence {

  private static final DirectSequence INFINITARY_PSI = new A049417();

  /** Construct the sequence. */
  public A240111() {
    super(1, new A000027(), n -> Functions.DEDEKIND_PSI.z(n).compareTo(INFINITARY_PSI.a(n)) < 0);
  }
}
