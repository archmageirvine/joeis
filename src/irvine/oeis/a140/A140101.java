package irvine.oeis.a140;

/**
 * A140101 Start with Y(0)=0, X(1)=1, Y(1)=2. For n &gt; 1, choose least positive integers Y(n) &gt; X(n) such that neither Y(n) nor X(n) appear in {Y(k), 1 &lt;= k &lt; n} or {X(k), 1 &lt;= k &lt; n} and such that Y(n)-X(n) does not appear in {Y(k)-X(k), 1 &lt;= k &lt; n} or {Y(k)+X(k), 1 &lt;= k &lt; n}; sequence gives Y(n) (for X(n) see A140100).
 * @author Gregory Morse
 */
public class A140101 extends A140100 {

  /** Construct the sequence. */
  public A140101() {
    super(0, (x, y) -> y);
  }
}
