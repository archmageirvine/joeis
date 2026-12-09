package irvine.oeis.a394;

import irvine.oeis.Combiner;
import irvine.oeis.a393.A393744;

/**
 * A394863 Number of chiral pairs of polyominoes with n octagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {8,8}.
 * Schläfli symbol {8,8}.
 * @author Gregory Morse
 */
public class A394863 extends Combiner {

  /** Construct the sequence. */
  public A394863() {
    super(new A394862(), new A393744(), SUBTRACT);
  }
}
