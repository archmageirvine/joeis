package irvine.oeis.a119;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A119994 Fixed point of the morphism a -&gt; {a, a + 1, Prime(a + 1)}, beginning with 0.
 * @author Gregory Morse
 */
public class A119994 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A119994() {
    super(0, Z.ZERO, v -> List.of(v, v.add(1), Functions.PRIME.z(v.add(1))));
  }
}
