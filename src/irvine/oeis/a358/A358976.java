package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A358976 Numbers that are coprime to the sum of their factorial base digits (A034968).
 * @author Gregory Morse
 */
public class A358976 extends FilterSequence {

  /** Construct the sequence. */
  public A358976() {
    super(1, new A001477(), n -> n.gcd(ZUtils.factorialBaseList(n).stream().reduce(Z.ZERO, Z::add)).equals(Z.ONE));
  }
}
