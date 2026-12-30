package irvine.oeis.a308;

/**
 * A308058 Lexicographically earliest sequence of positive terms such that for any distinct m and n, a(m) * a(m+1)^2 &lt;&gt; a(n) * a(n+1)^2.
 * @author Gregory Morse
 */
public class A308058 extends A308057 {

  /** Construct the sequence. */
  public A308058() {
    super((x, y) -> x.multiply(y.square()));
  }
}
