package irvine.oeis.a060;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a122.A122683;

/**
 * A060810 Numbers whose squares have their digits in strictly increasing order.
 * @author Georg Fischer
 */
public class A060810 extends FiniteSequence {

  /** Construct the sequence. */
  public A060810() {
    super(1, FINITE, Arrays.stream(new A122683().getInitTerms()).map(Z::sqrt).toArray(Z[]::new));
  }
}
