package irvine.oeis.a308;

/**
 * A308073 Lexicographically earliest sequence of positive terms such that for any distinct m and n, a(m) + dup(a(m+1)) &lt;&gt; a(n) + dup(a(n+1)) (where dup corresponds to A020330).
 * @author Gregory Morse
 */
public class A308073 extends A308057 {

  /** Construct the sequence. */
  public A308073() {
    super((x, y) -> x.add(y.shiftLeft(y.bitLength())).add(y));
  }
}
