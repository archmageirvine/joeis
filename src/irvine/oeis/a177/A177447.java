package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.triangle.SubpartitionSequence;

/**
 * A177447 G.f.: Sum_{n&gt;=0} a(n)*x^n/(1+x)^(n^2) = 1+x.
 * @author Gregory Morse
 */
public class A177447 extends SubpartitionSequence {

  /** Construct the sequence. */
  public A177447() {
    super(n -> Z.valueOf((long) n * (n - 1)));
  }
}
