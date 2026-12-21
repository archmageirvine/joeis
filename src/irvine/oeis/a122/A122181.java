package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A122181 Numbers k that can be written as k = x*y*z with 1 &lt; x &lt; y &lt; z (A122180(k) &gt; 0).
 * @author Gregory Morse
 */
public class A122181 extends FilterSequence {

  /** Construct the sequence. */
  public A122181() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n).compareTo(Z.valueOf(6)) > 0);
  }
}
