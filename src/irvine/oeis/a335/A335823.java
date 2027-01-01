package irvine.oeis.a335;

import irvine.oeis.a080.A080779;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A335823 Triangle read by rows: A080779 with rows reversed.
 * @author Gregory Morse
 */
public class A335823 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A335823() {
    super(new A080779());
    setOffset(1);
  }
}
