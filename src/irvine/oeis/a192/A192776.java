package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.a006.A006995;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192776 Squares of binary palindromes.
 * @author Gregory Morse
 */
public class A192776 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192776() {
    super(1, new A006995(), t -> new Z(t.square().toString(2)));
  }
}
