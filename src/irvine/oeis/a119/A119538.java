package irvine.oeis.a119;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A119538 Fixed point of the morphism a -&gt; {a, a + 1, 2a + 2} beginning with 0.
 * @author Gregory Morse
 */
public class A119538 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A119538() {
    super(1, Z.ZERO, v -> List.of(v, v.add(1), v.add(1).multiply2()));
  }
}
