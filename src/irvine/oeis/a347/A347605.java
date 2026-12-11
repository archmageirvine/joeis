package irvine.oeis.a347;

import irvine.oeis.a238.A238000;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A347605 Number of partitions of n^n into n or more parts.
 * @author Gregory Morse
 */
public class A347605 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A347605() {
    super(0, (n, s) -> s[2].a(n).add(s[1].a(n)).subtract(s[0].a(n)),
      source(0, new A238000()), source(0, new A347606()), source(0, new A347607()));
  }
}
