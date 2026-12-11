package irvine.oeis.a239;

import irvine.oeis.a000.A000523;
import irvine.oeis.a011.A011371;
import irvine.oeis.a061.A061168;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A239091 Prefix overlap of dictionary consisting of binary expansions of 0 through n.
 * @author Gregory Morse
 */
public class A239091 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A239091() {
    super(1, (n, s) -> s[2].a(n).subtract(s[1].a(n)).add(s[0].a(n)),
      source(1, new A000523()), source(0, new A011371()), source(1, new A061168()));
  }
}
