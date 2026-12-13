package irvine.oeis.a219;

import irvine.math.z.Zeckendorf;
import irvine.oeis.a022.A022342;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219640
 * @author Gregory Morse
 */
public class A219640 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219640() {
    super(0, new A022342(), n -> n.subtract(Zeckendorf.encode(n).bitCount()));
  }
}
