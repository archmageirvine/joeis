package irvine.oeis.a339;

import irvine.oeis.a332.A332304;
import irvine.oeis.a332.A332305;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A339435 G.f.: Sum_{k&gt;=0} (-1)^k * k! * x^(k*(k + 1)/2) / Product_{j=1..k} (1 - x^j).
 * @author Gregory Morse
 */
public class A339435 extends PairTransformSequence {

  /** Construct the sequence. */
  public A339435() {
    super(0, new A332304(), new A332305(), (n, u, v) -> v.subtract(u));
  }
}
