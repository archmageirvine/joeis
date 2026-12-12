package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a197.A197657;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A209352 Number of initially rising meander words, where each letter of the cyclic 6-ary alphabet occurs n times.
 * @author Gregory Morse
 */
public class A209352 extends PrependSequence {

  /** Construct the sequence. */
  public A209352() {
    super(0, new SimpleTransformSequence(new A197657(), Z::square), Z.ONE);
  }
}
