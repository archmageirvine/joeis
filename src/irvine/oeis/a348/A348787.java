package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a347.A347113;

/**
 * A348787 Indices k such that (8/9)*k &lt; A347113(k) &lt; (5/4)*k.
 * @author Gregory Morse
 */
public class A348787 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A348787() {
    super(1, 1, new A347113(),
      (k, v) -> v.multiply(9).compareTo(Z.valueOf(8L * k)) > 0 && v.multiply(4).compareTo(Z.valueOf(5L * k)) < 0);
  }
}
