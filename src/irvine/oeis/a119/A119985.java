package irvine.oeis.a119;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A119985 Fixed point of the morphism a -&gt; {a, floor(3a/2), 2a}, beginning with 1.
 * @author Gregory Morse
 */
public class A119985 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A119985() {
    super(0, Z.ONE, v -> List.of(v, v.multiply(3).divide(2), v.multiply2()));
  }
}
