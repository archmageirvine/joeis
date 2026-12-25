package irvine.oeis.a220;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a141.A141285;
import irvine.oeis.a194.A194446;

/**
 * A220517 First differences of A225600. Also A141285 and A194446 interleaved.
 * @author Gregory Morse
 */
public class A220517 extends InterleaveSequence {

  /** Construct the sequence. */
  public A220517() {
    super(1, new A141285(), new A194446());
  }
}
