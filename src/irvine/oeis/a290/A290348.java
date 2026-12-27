package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.a330.A330719;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A290348 Denominators of the Harary index for the n-halved cube graph.
 * @author Gregory Morse
 */
public class A290348 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A290348() {
    super(1, new A330719(), Z::makeOdd);
  }
}
