package irvine.oeis.a322;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322463 Reverse runs of zeros in binary expansion of n and convert back to decimal.
 * @author Gregory Morse
 */
public class A322463 extends LambdaSequence {

  protected A322463(final char digit) {
    super(0, n -> {
      final String s = Long.toBinaryString(n);
      final String[] runs = s.split("(?<=0)(?=1)|(?<=1)(?=0)");
      final Deque<String> stack = new ArrayDeque<>();
      for (final String run : runs) {
        if (run.charAt(0) == digit) {
          stack.push(run);
        }
      }
      final StringBuilder res = new StringBuilder();
      for (final String run : runs) {
        res.append(run.charAt(0) == digit ? stack.pop() : run);
      }
      return new Z(res.toString(), 2);
    });
  }

  /** Construct the sequence. */
  public A322463() {
    this('0');
  }
}
