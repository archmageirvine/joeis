package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a049.A049417;

/**
 * A240112 Numbers where Dedekind psi is greater than infinitary Dedekind psi.
 * @author Gregory Morse
 */
public class A240112 extends FilterSequence {

  private static final DirectSequence INFINITARY_PSI = new A049417();

  /** Construct the sequence. */
  public A240112() {
    super(1, new A000027(), n -> Functions.DEDEKIND_PSI.z(n).compareTo(INFINITARY_PSI.a(n)) > 0);
  }
}
