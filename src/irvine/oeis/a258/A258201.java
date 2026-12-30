package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A258201 a(n) = smallest number encountered when iterating the map x -&gt; floor(tan(x)) starting from the initial value x = n.
 * @author Gregory Morse
 */
public class A258201 extends LambdaSequence {

  /** Construct the sequence. */
  public A258201() {
    super(0, n -> {
      Z k = Z.valueOf(n);
      Z min = k;
      while (true) {
        final Z next = A258020.step(k);
        if (next.equals(k)) {
          return min;
        }
        k = next;
        min = min.min(k);
      }
    });
  }
}
