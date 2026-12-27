package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080317 a(n) = A007088(A080316(n)).
 * @author Gregory Morse
 */
public class A080317 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080317() {
    super(0, new A080316(), t -> new Z(t.toString(2)));
  }
}
