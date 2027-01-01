package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.a090.A090252;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354764 Squarefree kernel of A090252(n) (cf. A007947).
 * @author Gregory Morse
 */
public class A354764 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354764() {
    super(1, new A090252(), Functions.RAD::z);
  }
}
