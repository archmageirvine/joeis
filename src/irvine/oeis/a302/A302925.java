package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A302925 Central half-moments of a Fibonacci-geometric probability distribution.
 * @author Gregory Morse
 */
public class A302925 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A302925() {
    super(1, new A302924().skip(), Z::divide2);
  }
}
