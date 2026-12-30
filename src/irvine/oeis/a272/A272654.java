package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A272654 Binary words beginning with 1 which are abelian squares.
 * @author Gregory Morse
 */
public class A272654 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A272654() {
    super(1, new A272653(), t -> new Z(t.toString(2)));
  }
}
