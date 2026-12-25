package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.a030.A030019;
import irvine.oeis.transform.BinomialTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305004 Number of labeled hypertrees (connected acyclic antichains) spanning some subset of {1,...,n} without singleton edges.
 * @author Gregory Morse
 */
public class A305004 extends BinomialTransformSequence {

  /** Construct the sequence. */
  public A305004() {
    super(0, new SimpleTransformSequence(0, new A030019(), (n, v) -> n == 1 ? Z.ZERO : v), 0);
  }
}
