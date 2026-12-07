package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A374724 Quartet paradiddle Thue-Morse, with axiom {1} and morphism 1-&gt;{1,2,3,4,1,1}, 2-&gt;{2,1,4,3,2,2}, 3-&gt;{3,4,1,2,3,3}, 4-&gt;{4,3,2,1,4,4}.
 * 3-&gt;{3,4,1,2,3,3}, 4-&gt;{4,3,2,1,4,4}.
 * @author Gregory Morse
 */
public class A374724 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A374724() {
    super(0, Z.ONE, digitImages(1, "123411", "214322", "341233", "432144"));
  }
}
