package irvine.oeis.a317;

import irvine.oeis.a000.A000422;
import irvine.oeis.a246.A246564;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A317824 a(n) = A000422(n)^^A000422(n) (mod 10^len(A000422(n))), where ^^ indicates tetration or hyper-4 (e.g., 3^^4 = 3^(3^(3^3))).
 * @author Gregory Morse
 */
public class A317824 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A317824() {
    super(1, new A000422(), b -> A246564.residue(b, b.toString().length()));
  }
}
