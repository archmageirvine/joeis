package irvine.oeis.a183;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.LeastLambdaSequence;

/**
 * A183164 Least integer k such that k*arctan(n) and k*arctan(n+1) are separated by an integer.
 * @author Gregory Morse
 */
public class A183164 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A183164() {
    super(1, (n, k) -> ComputableReals.SINGLETON.atan(CR.valueOf(n)).multiply(k).floor()
      .compareTo(ComputableReals.SINGLETON.atan(CR.valueOf(n + 1)).multiply(k).floor()) < 0, 1, (n, k) -> 1);
  }
}
