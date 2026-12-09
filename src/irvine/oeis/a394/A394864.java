package irvine.oeis.a394;

import irvine.oeis.Combiner;
import irvine.oeis.a393.A393744;

/**
 * A394864 Number of achiral polyominoes with n octagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {8,8}.
 * symbol {8,8}.
 * @author Gregory Morse
 */
public class A394864 extends Combiner {

  /** Construct the sequence. */
  public A394864() {
    super(new A394862(), new A393744(), (a, b) -> b.multiply2().subtract(a));
  }
}
