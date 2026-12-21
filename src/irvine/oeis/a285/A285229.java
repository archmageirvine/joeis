package irvine.oeis.a285;

import irvine.oeis.MultisetComponents;
import irvine.oeis.a000.A000009;

/**
 * A285229 Expansion of g.f. Product_{j&gt;=1} 1/(1-y*x^j)^A000009(j), triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A285229 extends MultisetComponents {

  /** Construct the sequence. */
  public A285229() {
    super(0, new A000009().skip(1));
  }
}
