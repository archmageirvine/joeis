package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111077 Smallest squarefree integer &gt; the n-th term of the Fibonacci sequence.
 * @author Gregory Morse
 */
public class A111077 extends LambdaSequence {

  /** Construct the sequence. */
  public A111077() {
    super(0, n -> {
      Z k = Functions.FIBONACCI.z(n);
      do {
        k = k.add(1);
      } while (!Predicates.SQUARE_FREE.is(k));
      return k;
    });
  }
}
