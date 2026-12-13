package irvine.oeis.a342;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000695;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;
import irvine.oeis.a163.A163355;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A342217 The n-th and a(n)-th points of Hilbert's Hamiltonian walk (A059252, A059253) are symmetrical with respect to the line X=Y.
 * @author Gregory Morse
 */
public class A342217 extends MultiTransformSequence {

  private static final DirectSequence SPREAD = new A000695();
  private static final DirectSequence HILBERT = new A163355();

  /** Construct the sequence. */
  public A342217() {
    super(0, (self, n) -> HILBERT.a(SPREAD.a(self.s(0)).add(SPREAD.a(self.s(1)).multiply2())),
      "", new A059252(), new A059253());
  }
}
