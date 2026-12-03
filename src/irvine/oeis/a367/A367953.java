package irvine.oeis.a367;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A367953 Fixed point of the morphism 2 -&gt; {2,2,4}, t -&gt; {t-2,t,t,t+2} (for t &gt; 2), starting from {2}.
 * @author Gregory Morse
 */
public class A367953 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A367953() {
    super(1, Z.TWO, v -> v.equals(Z.TWO) ? List.of(v, v, v.add(2))
      : List.of(v.subtract(2), v, v, v.add(2)));
  }
}
