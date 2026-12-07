package irvine.oeis.a367;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A367951 Fixed point of the morphism 1 -&gt; {1,3}, t -&gt; {t-2,t,t,t+2} (for t &gt; 1), starting from {1}.
 * @author Gregory Morse
 */
public class A367951 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A367951() {
    super(1, Z.ONE, v -> v.equals(Z.ONE) ? List.of(v, v.add(2))
      : List.of(v.subtract(2), v, v, v.add(2)));
  }
}
