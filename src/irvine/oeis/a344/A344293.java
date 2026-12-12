package irvine.oeis.a344;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.a051.A051037;
import irvine.oeis.a056.A056239;

/**
 * A344293 5-smooth numbers n whose sum of prime indices A056239(n) is at least twice the number of prime indices A001222(n).
 * @author Gregory Morse
 */
public class A344293 extends FilterSequence {

  /** Construct the sequence. */
  public A344293() {
    super(1, new A051037(), n -> new A056239().a(n).compareTo(new A001222().a(n).multiply2()) >= 0);
  }
}
