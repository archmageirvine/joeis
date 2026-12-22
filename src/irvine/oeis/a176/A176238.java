package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A176238 Natural numbers n such that d(d(n)+1) &gt; 2.
 * @author Gregory Morse
 */
public class A176238 extends FilterSequence {

  /** Construct the sequence. */
  public A176238() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, Functions.SIGMA.z(0, n).add(1)).compareTo(Z.valueOf(2)) > 0);
  }
}
