package irvine.oeis.a371;

import irvine.oeis.a038.A038399;
import irvine.oeis.a246.A246564;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A371720 a(n) = m^^m mod 10^len(m), where m = A038399(n) and ^^ indicates tetration or hyper-4.
 * @author Gregory Morse
 */
public class A371720 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A371720() {
    super(1, new A038399(), b -> A246564.residue(b, b.toString().length()));
  }
}
