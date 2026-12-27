package irvine.oeis.a266;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a051.A051674;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266890 Squares whose arithmetic derivative is a square.
 * @author Gregory Morse
 */
public class A266890 extends PrependSequence {

  /** Construct the sequence. */
  public A266890() {
    // For k^2, the derivative divided by k^2 is twice the sum of e/p.
    // Its reduced denominator is squarefree; hence a square forces p | e for each odd p.
    super(1, new SimpleTransformSequence(new FilterSequence(1,
      new MultiplicativeClosureSequence(new PrependSequence(new A051674().skip(1), 2)),
      k -> Functions.ARD.z(k).multiply2().divide(k).isSquare()), Z::square), 0);
  }
}
