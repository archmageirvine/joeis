package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a336.A336957;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A338069 Even terms A336957(k) which are less than k, divided by 2, in order of appearance.
 * @author Gregory Morse
 */
public class A338069 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A338069() {
    super(1, new FilterSequence(1, new A336957(), (n, k) -> k.isEven() && k.compareTo(Z.valueOf(n)) < 0), Z::divide2);
  }
}
