package irvine.oeis.a317;

import irvine.oeis.a038.A038394;
import irvine.oeis.a246.A246564;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A317903 a(n) = A038394(n)^^A038394(n) (mod 10^len(A038394(n))), where ^^ indicates tetration or hyper-4 (e.g., 3^^4=3^(3^(3^3))).
 * @author Gregory Morse
 */
public class A317903 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A317903() {
    super(1, new A038394(), b -> A246564.residue(b, b.toString().length()));
  }
}
