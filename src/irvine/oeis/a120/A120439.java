package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.a014.A014574;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A120439 Average of twin-prime pairs modulo 5.
 * @author Gregory Morse
 */
public class A120439 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A120439() {
    super(1, new A014574(), v -> Z.valueOf(v.add(2).mod(5) - 2));
  }
}
