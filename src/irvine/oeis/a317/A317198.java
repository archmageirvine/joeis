package irvine.oeis.a317;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A317198 Yet another version of the ternary tribonacci word: fixed point of the morphism 1 -&gt; 1,0; 0 -&gt; 1,-1; -1 -&gt; 1; starting from a(0) = 1.
 * 1,-1; -1 -&gt; 1; starting from a(0) = 1.
 * @author Gregory Morse
 */
public class A317198 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A317198() {
    super(0, Z.ONE, v -> v.signum() > 0 ? List.of(Z.ONE, Z.ZERO)
      : (v.isZero() ? List.of(Z.ONE, Z.NEG_ONE) : List.of(Z.ONE)));
  }
}
