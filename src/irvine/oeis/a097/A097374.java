package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a257.A257309;

/**
 * A097374 Perfect 4-composites: a perfect 4-composite is a natural number that can be represented in the form a^(a^(a^........(a^(a) ) ) ) for some natural number a and some number b&gt;=1 of up-arrows.
 * @author Gregory Morse
 */
public class A097374 extends LambdaSequence {

  /** Construct the sequence. */
  public A097374() {
    this(DirectSequence.forceCreate(1, new A257309()));
  }

  private A097374(final DirectSequence a257309) {
    super(1, n -> a257309.a(Z.valueOf(n).add(2)));
  }
}
