package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a079.A079277;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285707 a(n) = gcd(n, A079277(n)), a(1) = 1.
 * @author Gregory Morse
 */
public class A285707 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A285707() {
    super(1, new PrependSequence(new A079277(), Z.ONE), (n, v) -> v.gcd(Z.valueOf(n)));
  }
}
