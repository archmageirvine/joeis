package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A109072 Number of decimal digits (counted with multiplicity) in n but not in n^2.
 * @author Gregory Morse
 */
public class A109072 extends LambdaSequence {

  protected A109072(final boolean reverse) {
    super(0, n -> {
      final String s = n.toString();
      final String t = Z.valueOf(n).square().toString();
      final String included = reverse ? t : s;
      final String excluded = reverse ? s : t;
      return Z.valueOf(included.chars().filter(c -> excluded.indexOf(c) < 0).count());
    });
  }

  /** Construct the sequence. */
  public A109072() {
    this(false);
  }
}
