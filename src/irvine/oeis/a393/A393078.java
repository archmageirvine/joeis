package irvine.oeis.a393;

import irvine.math.z.ZUtils;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001228;

/**
 * A393078 The order of the Monster simple group in the factorial number system.
 * @author Gregory Morse
 */
public class A393078 extends FiniteSequence {

  /** Construct the sequence. */
  public A393078() {
    super(1, FINITE, ZUtils.factorialBaseList(new A001228().skip(25).next()));
  }
}
