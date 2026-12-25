package irvine.oeis.a304;

import irvine.oeis.a305.A305004;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304939 Number of labeled nonempty hypertrees (connected antichains with no cycles) spanning some subset of {1,...,n} without singleton edges.
 * @author Gregory Morse
 */
public class A304939 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304939() {
    super(0, new A305004(), (n, v) -> n == 0 ? v : v.subtract(1));
  }
}
