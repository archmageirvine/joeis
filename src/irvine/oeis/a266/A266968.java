package irvine.oeis.a266;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;

/**
 * A266968 Number of ordered ways to write n as x^5+y^4+z^3+w*(w+1)/2, where x, y, z and w are nonnegative integers with z &gt; 0 and w &gt; 0.
 * @author Gregory Morse
 */
public class A266968 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A266968() {
    super(0, k -> k.pow(5), k -> k.pow(4), k -> k.add(1).pow(3), k -> Functions.TRIANGULAR.z(k.add(1)));
  }
}
