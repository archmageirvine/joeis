package irvine.oeis.a242;

import irvine.math.z.Z;
import irvine.oeis.a125.A125134;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A242397 a(n) is the number of different bases b such that the Brazilian numbers A125134(n) remain a repdigit number.
 * @author Gregory Morse
 */
public class A242397 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A242397() {
    super(1, new A125134(), n -> Z.valueOf(A125134.representations(n.longValueExact())));
  }
}
