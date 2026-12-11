package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.oeis.a006.A006881;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A309356 MM-numbers of labeled simple covering graphs.
 * @author Gregory Morse
 */
public class A309356 extends DistinctMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A309356() {
    super(1, new SimpleTransformSequence(new A006881(), Functions.PRIME::z));
  }
}
